package com.logan.techmod.item;

import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;

/** Surveying pick — yields much purer crushed ore when mining tin. */
public class ProspectorPickItem extends PickaxeItem {
    public ProspectorPickItem(Tier tier, Properties properties) {
        super(tier, properties);
    }
}
