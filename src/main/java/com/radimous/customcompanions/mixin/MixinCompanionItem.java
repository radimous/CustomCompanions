package com.radimous.customcompanions.mixin;

import com.radimous.customcompanions.Config;
import com.radimous.customcompanions.CustomCompanions;
import iskallia.vault.item.CompanionItem;
import iskallia.vault.www.patreon.PatreonManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.HashMap;
import java.util.Map;

@Mixin(value = CompanionItem.class, remap = false)
public class MixinCompanionItem {
    @Redirect(method = "generateLegendCompanion", at = @At(value = "INVOKE", target = "Liskallia/vault/www/patreon/PatreonManager;getAllPlayers()Ljava/util/Map;"))
    private static Map<String, String> gap(PatreonManager instance){

        // entry example: <"HoY_82", "Vault Champion">
        Map<String, String> players = new HashMap<>();
        var customNames = CustomCompanions.getNames();
        for (String name : customNames) {
            players.put(name, ""); // we don't give a fuck about tier
        }


        if (Config.KEEP_PATREONS.get()){
            for (String name : instance.getAllPlayers().keySet()){
                players.put(name, "");
            }
        }

        return players;
    }
}
