// Uso: java pruebas/CompararJars.java original/SistemaGestionContable.jar jar_corregido/SistemaGestionContable.jar
import java.lang.reflect.*; import java.net.*; import java.io.File; import java.util.*;
public class CompararJars {
  static Object[] apps = new Object[2];
  static String run(Object app,int t,double x,double y) throws Exception {
    Class<?> c=app.getClass();
    Method v=c.getDeclaredMethod("validar",int.class,double.class,double.class), k=c.getDeclaredMethod("calcular",int.class,double.class,double.class);
    v.setAccessible(true); k.setAccessible(true);
    try { v.invoke(app,t,x,y); } catch(InvocationTargetException e){ return "MENSAJE"; }
    return String.format(Locale.US, t==3?"%.0f":"%.2f", (Double)k.invoke(app,t,x,y));
  }
  public static void main(String[] a) throws Exception {
    for(int i=0;i<2;i++){ ClassLoader l=new URLClassLoader(new URL[]{new File(a[i]).toURI().toURL()},ClassLoader.getPlatformClassLoader()); Constructor<?> k=l.loadClass("contable.Main").getConstructor(); apps[i]=k.newInstance(); }
    String[] n={"Facturacion","Descuentos","Nomina","Inventario","Utilidades"};
    double[][] d={{0,500,50},{0,200,20},{0,300,0},{0,50,60},{1,100,10},{1,80,25},{1,100,101},{2,600,60},{2,850,80.33},{2,60,600},{3,100,20},{3,45,45},{3,10,2.5},{3,5,6},{4,1000,400},{4,400,1000},{4,-1,0}};
    for(double[] r:d) System.out.printf(Locale.US,"%-12s %8.2f %8.2f  original=%-9s corregido=%s%n",n[(int)r[0]],r[1],r[2],run(apps[0],(int)r[0],r[1],r[2]),run(apps[1],(int)r[0],r[1],r[2]));
    System.exit(0);
  }
}
