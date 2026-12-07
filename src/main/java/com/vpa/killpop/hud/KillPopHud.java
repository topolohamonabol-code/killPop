package com.vpa.killpop.hud;

import com.vpa.killpop.config.KillPopConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class KillPopHud {
 private static final Identifier DEFAULT_IMAGE=Identifier.of("killpop","textures/gui/default_kill.png");private static final List<Identifier> FRAMES=new ArrayList<>();private static String loadedPath="";private static int cw=1230,ch=1278;private static long startedAt;private static boolean playerKill;
 private KillPopHud(){} public static void show(boolean p){playerKill=p;startedAt=System.currentTimeMillis();}
 public static void renderPreview(DrawContext c,int x,int y,int w,int h){MinecraftClient m=MinecraftClient.getInstance();ensure(m,KillPopConfig.get().imagePath);Identifier t=FRAMES.isEmpty()?DEFAULT_IMAGE:FRAMES.get(0);int sw=FRAMES.isEmpty()?1230:cw,sh=FRAMES.isEmpty()?1278:ch;c.drawTexture(RenderPipelines.GUI_TEXTURED,t,x,y,0f,0f,w,h,sw,sh,sw,sh);}
 private static void ensure(MinecraftClient m,String p){String q=p==null?"":p;if(q.equals(loadedPath))return;for(Identifier i:FRAMES)m.getTextureManager().destroyTexture(i);FRAMES.clear();loadedPath=q;if(q.isBlank())return;try{Path f=Path.of(q);if(!Files.isRegularFile(f))return;if(q.toLowerCase().endsWith(".gif")){try(ImageInputStream in=ImageIO.createImageInputStream(f.toFile())){Iterator<ImageReader> it=ImageIO.getImageReaders(in);if(!it.hasNext())return;ImageReader r=it.next();r.setInput(in);int n=Math.min(r.getNumImages(true),120);for(int i=0;i<n;i++)register(m,r.read(i),i);r.dispose();}}else{BufferedImage b=ImageIO.read(f.toFile());if(b!=null)register(m,b,0);}}catch(Exception e){System.err.println("[KillPop] Image error: "+e.getMessage());}}
 private static void register(MinecraftClient m,BufferedImage b,int i)throws Exception{cw=b.getWidth();ch=b.getHeight();ByteArrayOutputStream o=new ByteArrayOutputStream();ImageIO.write(b,"png",o);NativeImage ni=NativeImage.read(new ByteArrayInputStream(o.toByteArray()));Identifier id=Identifier.of("killpop","custom/frame_"+i);m.getTextureManager().registerTexture(id,new NativeImageBackedTexture(()->"KillPop frame "+i,ni));FRAMES.add(id);}
 public static void render(DrawContext c,net.minecraft.client.render.RenderTickCounter tick){var cfg=KillPopConfig.get();if(!cfg.effectEnabled||startedAt==0)return;MinecraftClient m=MinecraftClient.getInstance();if(m.player==null||m.options.hudHidden)return;ensure(m,cfg.imagePath);long dur=Math.max(250,(long)(cfg.durationTicks*50.0/Math.max(.25,cfg.speed)));long elapsed=System.currentTimeMillis()-startedAt;if(elapsed>=dur){startedAt=0;return;}double prog=Math.min(1,elapsed/(double)dur);double scale="ZOOM_POP".equals(cfg.animation)?.55+.45*Math.min(1,prog*5):1;int w=Math.max(24,(int)(128*cfg.scale*scale)),h=Math.max(24,(int)(133*cfg.scale*scale));int x=(m.getWindow().getScaledWidth()-w)/2+cfg.offsetX,y=(m.getWindow().getScaledHeight()-h)/2+cfg.offsetY;if("JUMP_UP".equals(cfg.animation))y-=(int)((1-prog)*55);if("DROP_DOWN".equals(cfg.animation))y+=(int)((1-prog)*55);int border=playerKill?0xFFFF5555:0xFFFFB347;c.fill(x-3,y-3,x+w+3,y+h+3,0x99000000);Identifier t=DEFAULT_IMAGE;if(!FRAMES.isEmpty()){int f=cfg.imagePath.toLowerCase().endsWith(".gif")?(int)((elapsed/Math.max(30,100/Math.max(.25,cfg.speed)))%FRAMES.size()):0;t=FRAMES.get(f);}int sw=FRAMES.isEmpty()?1230:cw,sh=FRAMES.isEmpty()?1278:ch;int tint=0xFFFFFFFF;if("FADE_IN_OUT".equals(cfg.animation)){double a=Math.min(1,Math.min(prog*5,(1-prog)*5));tint=((int)(Math.max(0,a)*255)<<24)|0x00FFFFFF;}c.drawTexture(RenderPipelines.GUI_TEXTURED,t,x,y,0f,0f,w,h,sw,sh,sw,sh,tint);c.fill(x-3,y-3,x+w+3,y,border);c.fill(x-3,y+h,x+w+3,y+h+3,border);c.fill(x-3,y,x,y+h,border);c.fill(x+w,y,x+w+3,y+h,border);}
}
