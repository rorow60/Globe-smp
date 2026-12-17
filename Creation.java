package dev.customcreations;

import org.bukkit.Material;

/** One custom model (weapon, tool, rod, furniture, pet, chest). */
public record Creation(String id, String name, Kind kind, Material base) {

    public enum Kind {
        WEAPON, TOOL, ROD, FURNITURE, PET, CHEST;

        public static Kind parse(String s) {
            return valueOf(s.trim().toUpperCase(java.util.Locale.ROOT));
        }

        /** Placed in the world as an armor stand instead of being held. */
        public boolean placeable() {
            return this == FURNITURE || this == PET || this == CHEST;
        }
    }
}
