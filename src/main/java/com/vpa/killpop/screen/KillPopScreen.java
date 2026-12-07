package com.vpa.killpop.screen;

import com.vpa.killpop.KillPopClient;
import com.vpa.killpop.config.KillPopConfig;
import com.vpa.killpop.hud.KillPopHud;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.GraphicsEnvironment;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public final class KillPopScreen extends Screen {
 private final Screen parent; private int y; private boolean draggingPreview;
 public KillPopScreen(){this(null);} public KillPopScreen(Screen parent){super(Text.literal("KillPop Settings"));this.parent=parent;}
 @Override protected void init(){clearChildren();int c=width/2;y=Math.max(28,height/2-145);
 toggle("Player Kills",()->KillPopConfig.get().playerKills,v->KillPopConfig.get().playerKills=v,c); toggle("Mob Kills",()->KillPopConfig.get().mobKills,v->KillPopConfig.get().mobKills=v,c); toggle("Kill Sound",()->KillPopConfig.get().soundEnabled,v->KillPopConfig.get().soundEnabled=v,c); toggle("Visual Effect",()->KillPopConfig.get().effectEnabled,v->KillPopConfig.get().effectEnabled=v,c);
 add("Choose Image / GIF",c,this::chooseImage);add("Choose OGG Sound",c,this::chooseSound);add("Reset Media to Defaults",c,()->{KillPopConfig.get().imagePath="";KillPopConfig.get().soundPath="";saveAndRefresh();});
 add("Animation: "+KillPopConfig.get().animation,c,()->{String[] a={"INSTANT_POP","JUMP_UP","DROP_DOWN","FADE_IN_OUT","ZOOM_POP"};KillPopConfig q=KillPopConfig.get();int i=0;for(int n=0;n<a.length;n++)if(a[n].equals(q.animation))i=n;q.animation=a[(i+1)%a.length];saveAndRefresh();});
 add("Size: "+KillPopConfig.get().scale+" (- / +)",c,()->{var q=KillPopConfig.get();q.scale=q.scale>=2?0.5:Math.min(2,q.scale+0.25);saveAndRefresh();});
 add("Move X: "+KillPopConfig.get().offsetX+" (+20)",c,()->{var q=KillPopConfig.get();q.offsetX+=20;if(q.offsetX>240)q.offsetX=-240;saveAndRefresh();});
 add("Move Y: "+KillPopConfig.get().offsetY+" (+20)",c,()->{var q=KillPopConfig.get();q.offsetY+=20;if(q.offsetY>180)q.offsetY=-180;saveAndRefresh();});
 add("Duration: "+KillPopConfig.get().durationTicks+" ticks",c,()->{var q=KillPopConfig.get();q.durationTicks+=10;if(q.durationTicks>100)q.durationTicks=10;saveAndRefresh();});
 add("Speed: "+KillPopConfig.get().speed,c,()->{var q=KillPopConfig.get();q.speed+=0.25;if(q.speed>2)q.speed=0.5;saveAndRefresh();});add("Test Player Kill",c,()->KillPopClient.triggerKillEffect(true));add("Test Mob Kill",c,()->KillPopClient.triggerKillEffect(false));add("Done",c,this::close);}
 private void toggle(String l,java.util.function.BooleanSupplier g,java.util.function.Consumer<Boolean>s,int c){add(l+": "+(g.getAsBoolean()?"ON":"OFF"),c,()->{s.accept(!g.getAsBoolean());saveAndRefresh();});}
 private void add(String l,int c,Runnable r){addDrawableChild(ButtonWidget.builder(Text.literal(l),b->r.run()).dimensions(c-116,y,232,20).build());y+=22;}
 private void chooseImage(){Path p=chooseFile("Select image/GIF",new String[]{"png","jpg","jpeg","gif"});if(p==null)return;try{Path d=net.fabricmc.loader.api.FabricLoader.getInstance().getConfigDir().resolve("killpop/media");Files.createDirectories(d);Path t=d.resolve("custom_effect."+extension(p));Files.copy(p,t,StandardCopyOption.REPLACE_EXISTING);KillPopConfig.get().imagePath=t.toAbsolutePath().toString();saveAndRefresh();}catch(IOException e){System.err.println(e.getMessage());}}
 private void chooseSound(){Path p=chooseFile("Select OGG",new String[]{"ogg"});if(p==null)return;try{Path pack=net.fabricmc.loader.api.FabricLoader.getInstance().getGameDir().resolve("resourcepacks/KillPopCustomAudio");Path s=pack.resolve("assets/killpop/sounds/custom_kill.ogg");Files.createDirectories(s.getParent());Files.copy(p,s,StandardCopyOption.REPLACE_EXISTING);Files.writeString(pack.resolve("pack.mcmeta"),"{\"pack\":{\"pack_format\":46,\"description\":\"KillPop custom audio\"}}\n");Files.writeString(pack.resolve("assets/killpop/sounds.json"),"{\"custom_kill\":{\"sounds\":[{\"name\":\"killpop:custom_kill\"}]}}\n");KillPopConfig.get().soundPath=p.toAbsolutePath().toString();saveAndRefresh();}catch(IOException e){System.err.println(e.getMessage());}}
 private Path chooseFile(String t,String[] e){if(GraphicsEnvironment.isHeadless())return null;JFileChooser c=new JFileChooser();c.setDialogTitle(t);c.setAcceptAllFileFilterUsed(false);c.setFileFilter(new FileNameExtensionFilter(t,e));return c.showOpenDialog(null)==JFileChooser.APPROVE_OPTION?c.getSelectedFile().toPath():null;}
 private static String extension(Path p){String n=p.getFileName().toString();int d=n.lastIndexOf('.');return d<0?"png":n.substring(d+1).toLowerCase();}
 private void saveAndRefresh(){KillPopConfig.save();if(client!=null)init();}
 @Override public boolean mouseClicked(double x,double yy,int b){int l=width-104;if(b==0&&x>=l&&x<=l+84&&yy>=44&&yy<=128){draggingPreview=true;return true;}return super.mouseClicked(x,yy,b);}
 @Override public boolean mouseReleased(double x,double yy,int b){if(b==0&&draggingPreview){draggingPreview=false;KillPopConfig.save();return true;}return super.mouseReleased(x,yy,b);}
 @Override public boolean mouseDragged(double x,double yy,int b,double dx,double dy){if(draggingPreview&&b==0){var q=KillPopConfig.get();q.offsetX+=(int)dx;q.offsetY+=(int)dy;return true;}return super.mouseDragged(x,yy,b,dx,dy);}
 @Override public void close(){KillPopConfig.save();if(client!=null)client.setScreen(parent);}
 @Override public void render(net.minecraft.client.gui.DrawContext c,int mx,int my,float d){renderBackground(c,mx,my,d);c.drawCenteredTextWithShadow(textRenderer,title,width/2,12,0xFFFFFF);int l=width-104;c.fill(l,44,l+84,128,0xAA222222);KillPopHud.renderPreview(c,l+4,48,76,76);c.drawCenteredTextWithShadow(textRenderer,Text.literal("PNG/JPG/GIF | OGG"),width/2,height-14,0xAAAAAA);super.render(c,mx,my,d);}
}
