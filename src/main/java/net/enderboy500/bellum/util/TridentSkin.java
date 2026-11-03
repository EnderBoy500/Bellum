package net.enderboy500.bellum.util;

import net.enderboy500.enderlib.item.component.EnderLibComponents;
import net.enderboy500.enderlib.item.skin.ComponentSkin;
import net.enderboy500.enderlib.util.ModifiedComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class TridentSkin extends ComponentSkin {
    private final TridentSkin.Modifier modifier;

    public TridentSkin(String id, Identifier modelId, Modifier modifier) {
        super(id, modelId);
        this.modifier = modifier;
    }

    @Override
    public <T> List<ModifiedComponent<T>> modifiedComponents(ItemStack itemStack) {
        return modifier.modifiedComponents();
    }

    public static class Modifier {
        private final Identifier riptide;
        private final Identifier entityTexture;

        public Modifier(Identifier riptide, Identifier entityTexture) {
            this.riptide = riptide;
            this.entityTexture = entityTexture;
        }

        public <T> List<ModifiedComponent<T>> modifiedComponents() {
            List<ModifiedComponent<T>> list = new ArrayList();

            if (this.riptide != null) {
                list.add(ModifiedComponent.create(EnderLibComponents.CUSTOM_RIPTIDE_TEXTURE, this.riptide));
            }
            if (this.entityTexture != null) {
                list.add(ModifiedComponent.create(BellumDataComponents.TRIDENT_TEXTURE, this.entityTexture));
            }

            return list;
        }

        public static TridentSkin.Modifier createRiptideOnly(Identifier riptide) {
            return new TridentSkin.Modifier(riptide, null);
        }
        public static TridentSkin.Modifier create(Identifier entityTexture) {
            return new TridentSkin.Modifier(null, entityTexture);
        }
        public static TridentSkin.Modifier create(Identifier riptide, Identifier entityTexture) {
            return new TridentSkin.Modifier(riptide, entityTexture);
        }
        public static TridentSkin.Modifier create() {
            return new TridentSkin.Modifier(null, null);
        }

    }
}
