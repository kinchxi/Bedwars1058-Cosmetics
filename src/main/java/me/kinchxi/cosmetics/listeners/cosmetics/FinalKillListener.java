package me.kinchxi.cosmetics.listeners.cosmetics;

import com.andrei1058.bedwars.api.events.player.PlayerKillEvent;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Random;
import me.kinchxi.cosmetics.Cosmetics;
import me.kinchxi.cosmetics.api.cosmetics.CosmeticType;
import me.kinchxi.cosmetics.api.cosmetics.finalKill.FinalKillCosmetic;
import me.kinchxi.cosmetics.api.database.PlayerData;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityExplodeEvent;

public class FinalKillListener
implements Listener {
    @EventHandler
    public void onFinalKill(PlayerKillEvent e) {
        if (!e.getCause().isFinalKill()) {
            return;
        }
        PlayerData pd = Cosmetics.getPlayerData(e.getKiller());
        int id = pd.getSelectedCosmetic(CosmeticType.FINAL_KILL);
        if (id == -1) {
            return;
        }
        if (id == 0) {
            LinkedList indexes = new LinkedList();
            pd.getOwnedCosmetics().entrySet().stream().filter(m -> ((Integer)m.getKey()).equals(CosmeticType.FINAL_KILL.getId())).forEach(map -> indexes.addAll((Collection)map.getValue()));
            if (indexes.isEmpty()) {
                return;
            }
            int randIndex = (Integer)indexes.get(new Random().nextInt(indexes.size()));
            FinalKillCosmetic.getById((Integer)indexes.get(randIndex)).runEffect(e.getVictim().getLocation());
            return;
        }
        FinalKillCosmetic.getById(id).runEffect(e.getVictim().getLocation());
    }

    @EventHandler
    public void onExplode(EntityExplodeEvent e) {
        if (!(e.getEntity() instanceof TNTPrimed)) {
            return;
        }
        if (!e.getEntity().hasMetadata("FinalKillEffect")) {
            return;
        }
        e.setCancelled(true);
    }
}
