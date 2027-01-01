package br.com.maresindomitos;

import br.com.maresindomitos.entities.ModEntities;
import br.com.maresindomitos.entities.client.CorsarioModel;
import br.com.maresindomitos.entities.client.CorsarioRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@Mod(value = MaresIndomitos.MODID, dist = Dist.CLIENT)
public final class ClientSetup {
    public ClientSetup(IEventBus bus) {
        bus.addListener((EntityRenderersEvent.RegisterLayerDefinitions e) ->
                e.registerLayerDefinition(CorsarioRenderer.LAYER, CorsarioModel::createLayer));
        bus.addListener((EntityRenderersEvent.RegisterRenderers e) ->
                e.registerEntityRenderer(ModEntities.CORSARIO.get(), CorsarioRenderer::new));
    }
}
