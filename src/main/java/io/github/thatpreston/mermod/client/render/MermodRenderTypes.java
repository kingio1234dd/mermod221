package io.github.thatpreston.mermod.client.render;

import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class MermodRenderTypes {
    public static RenderType armorTranslucentCull(Identifier identifier) {
        return RenderTypes.entityTranslucentCull(identifier);
    }
    /**
     * TODO(26.3): the old enchant-glint overlay type was removed when vanilla reworked glint rendering.
     * Returns null for now, so the glowing pearl has no glint overlay until this is re-implemented.
     */
    public static RenderType armorEntityGlintCull() {
        return null;
    }
}
