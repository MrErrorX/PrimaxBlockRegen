package com.primaxstudios.model;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.data.BlockData;

public class BlockRegenData {
    private final Location location;
    private final Material originalMaterial;
    private final BlockData originalBlockData;
    private final long regenTime;
    private final boolean useCobblestone;

    public BlockRegenData(Location location, Material originalMaterial, BlockData originalBlockData, long regenTime, boolean useCobblestone) {
        this.location = location;
        this.originalMaterial = originalMaterial;
        this.originalBlockData = originalBlockData;
        this.regenTime = regenTime;
        this.useCobblestone = useCobblestone;
    }

    public Location getLocation() {
        return location;
    }

    public Material getOriginalMaterial() {
        return originalMaterial;
    }

    public BlockData getOriginalBlockData() {
        return originalBlockData;
    }

    public long getRegenTime() {
        return regenTime;
    }

    public boolean isUseCobblestone() {
        return useCobblestone;
    }
}

