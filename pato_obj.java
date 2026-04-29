import java.io.File;                  
import java.io.FileNotFoundException; 
import java.util.Scanner;
import java.util.ArrayList;
float mult = 1;
float posX = 512;
float posY = 400;
float angle = 0;
float angleDeg = 0;
float velX = 500;
float velY = 500;
float inc = 0.5;
boolean contact = false;
float cX = 0;
float cY = 0;
ArrayList<ArrayList<Float>> vertex = new ArrayList<>();
ArrayList<ArrayList<int>> faces = new ArrayList<>();
int bounceCount = 0;
void updateFrameVel()
{
  posX += velX/ frameRate;
  posY += velY/ frameRate;
  

}
void onContact()
{
 
  contact = false;
  updateDir(posX, posY);
  int sigX = posX >= 0 ? 1 : -1;
  int sigY = posY >= 0 ? 1 : -1;
  posX -= cX*sigX;
  posY -= cY*sigY ;
  cX = 0;
  cY = 0;
}
boolean isOutY(float y)
{
  return (y > height || y < 0);
}
boolean isOutX(float x)
{
  return (x > width || x < 0);
}
void updateDir(float x, float y)
{
    if(isOutY(y))
  {
     hue = (int)(hue + 137.45) % 360;
     mult = Math.min(10, mult + 0.5);
     if(mult > 10 || mult < 1) inc *= -1;
    velY *= -1;
    bounceCount += 1;
  }
  if(isOutX(x))
  {
     hue = (int)(hue + 137.45) % 360;
     mult += inc;
     if(mult > 10 || mult < 1) inc *= -1;
     
    velX *= -1;
    bounceCount += 1;
  }
}
ArrayList<Float> rotateAroundX(float x, float y, float z, float angle)
{
  ArrayList<Float> ret = new ArrayList<>();
  float nx = (float) (y * Math.cos(angle)  - z * Math.sin(angle));
  float ny = (float) (y * Math.sin(angle)  + z * Math.cos(angle));
  ret.add(nx);
  ret.add(ny);
  ret.add(z);
  return ret;
}
ArrayList<Float> rotateAroundY(float x, float y, float z, float angle)
{
  ArrayList<Float> ret = new ArrayList<>();
  float nx = (float) (x * Math.cos(angle)  + z * Math.sin(angle));
  float nz = (float) (-x * Math.sin(angle) + z * Math.cos(angle));
  ret.add(nx);
  ret.add(y);
  ret.add(nz);
  return ret;
}
ArrayList<Float> rotateAroundZ(float x, float y, float z, float angle)
{
  ArrayList<Float> ret = new ArrayList<>();
  float nx = (float) (x * Math.cos(angle)  - y * Math.sin(angle));
  float ny = (float) (x * Math.sin(angle) + y * Math.cos(angle));
  ret.add(nx);
  ret.add(ny);
   ret.add(z);
  return ret;
}
void loadFile()
{
   background(0,0,0);
  File myObj = new File("C:\\Users\\rodrigues.ezequias.GRUPOMARISTA\\Documents\\Processing\\sketch_3d\\humano.obj");
  try (Scanner myReader = new Scanner(myObj)) {
     // posX = mouseX;
     // posY = mouseY;
     int c = 0;
      while (myReader.hasNextLine()) {
        ArrayList<Float> point = new ArrayList<>();
        
        String data = myReader.nextLine();
        if(data.contains("v "))
        {
            String[] pdata = data.split("v ");
            String[] points = pdata[1].split(" ");
            float x =  Float.parseFloat(points[1]);
            float y = Float.parseFloat(points[2]);
            float z =  Float.parseFloat(points[3]);
            point.add(x);
            point.add(y);
            point.add(z);
            vertex.add(point);
        }else if(data.contains("f ")){
          //f 1//4061 2//4060 3//4067 4//4078 
          String[] pdata = data.split("f ");
        }
       
        c += 1;
        //angle = (float)Math.atan2(mouseY - posY, mouseX - posX);
       
      }
      
    } catch (FileNotFoundException e) {
      System.out.println("An error occurred.");
      e.printStackTrace();
    }
}
void render()
{
 vertex.forEach((point) ->{

    ArrayList<Float> rotated = new ArrayList<>();
    float x = point.get(0)*mult;;
    float y = point.get(1)*mult;;
    float z = point.get(2)*mult;;
    rotated.add(x);
    rotated.add(y);
    if(bounceCount % 3 == 0)
    {
       rotated = rotateAroundY(x,y,z,angle);
    }else if(bounceCount %2 ==0){
       rotated = rotateAroundZ(x,y,z,angle);
    }else{
      rotated = rotateAroundX(x,y,z,angle);
    }
     circle(posX+ rotated.get(0), posY+ rotated.get(1), 5);
    if(!contact && (isOutX(posX+ rotated.get(0)) || isOutY(posY+ rotated.get(1))))
    {
      cX = posX;
      cY = posY;
      contact = true;
    }
 });
   angle += 0.1;
      
}

void setup()
{
  size(1920,980);
  frameRate = (60);
  loadFile();
// noLoop();

 

  
}
int hue = 0;
void draw()
{
  background(0,0,0);
  colorMode(HSB, 360, 100, 100);
  fill(color( hue, 100,100));
   render();
   updateFrameVel();
   if(contact) updateDir(posX, posY);
   
}
