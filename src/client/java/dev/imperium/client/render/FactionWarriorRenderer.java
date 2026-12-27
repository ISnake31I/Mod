package dev.imperium.client.render;
import dev.imperium.Imperium;import dev.imperium.client.model.FactionWarriorModel;import dev.imperium.entity.FactionWarrior;
import net.minecraft.client.renderer.entity.EntityRendererProvider;import net.minecraft.client.renderer.entity.MobRenderer;import net.minecraft.resources.ResourceLocation;
public final class FactionWarriorRenderer extends MobRenderer<FactionWarrior,FactionWarriorModel>{
 private final ResourceLocation texture;
 public FactionWarriorRenderer(EntityRendererProvider.Context c,String variant){
  super(c,new FactionWarriorModel(c.bakeLayer(FactionWarriorModel.layer(variant)),variant),.45F);
  String name=switch(variant){case "chaos_marine"->"chaos_marine";case "necron_warrior"->"necron_warrior";case "tau_fire_warrior"->"tau_fire_warrior";case "aeldari_guardian"->"aeldari_guardian";case "tyranid_warrior"->"tyranid_warrior";default->variant;};
  this.texture=Imperium.id("textures/entity/"+name+".png");
 }
 @Override public ResourceLocation getTextureLocation(FactionWarrior entity){return texture;}
}
