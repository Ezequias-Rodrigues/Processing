void setup()
{
  size(1024,800);
  background(55,55,55);
  write("Ezequias", 212, 200);
  write("Academico em ciência da computação", 212, 400);
 
}

void write(String text, int x, int y)
{
  fill(20);
  rectMode(CENTER);
  rect(x+(text.length()*5), y, 200+ (text.length() % 8)*100, 150+ (text.length()*4));
  fill(255);
  textSize(20);
  text(text, x, y);
}
