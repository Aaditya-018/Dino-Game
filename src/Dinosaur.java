import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class Dinosaur extends JPanel implements ActionListener,KeyListener{
int boardwidth = 1200;
int boardheight = 300;

//Images
Image dinoImg;
Image dinoJumpImg;
Image dinoDeadImg;
Image cactus1Img;
Image cactus2Img;
Image cactus3Img;
Image trackImg;
Image gameOverImg;
Image restartImg;
Image cloudImg;

class Block{
    int x,y;
    int width,height;
    Image img;
    Block(int x,int y,int width,int height,Image img){
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.img = img;
    }
}
// Dinosaur
int DinoWidth =88;
int DinoHeight=94;
int DinoX = 50;
int DinoY = boardheight-DinoHeight;

Block Dino;

//Cactus
int cactus1Width = 34;
int cactus2Width = 69;
int cactus3Width = 102;
int cactusHeight = 70;

int cactusX = 1100;
int cactusY = boardheight - cactusHeight;
ArrayList <Block> cactusArray;
//clouds
ArrayList<Block> cloudArray;
int cloudWidth = 80;
int cloudHeight = 60;

int cloudSpawnTimer = 0;
int cloudSpawnInterval = 120;

//track
int trackWidth = 1200;
int trackHeight = 28;
int trackX = 0;
int trackY = boardheight-trackHeight;
Block track;

int trackX1 = 0;
int trackX2 = trackWidth;
//physics
int VelocityX = -12;

double gravity = 0.8;
double VelocityY = 0;
double jumpPower = -14;

boolean gameOver = false;
int score = 0;
int highScore = 0;

int spawnTimer = 0;
int spawnInterval = 120;

Timer gameloop;
// Timer placeCactusTimer;


public Dinosaur(){
    setPreferredSize(new Dimension(boardwidth,boardheight));
    setBackground(Color.white);
    setFocusable(true);
    addKeyListener(this);

    dinoImg = new ImageIcon(getClass().getResource("./img/dino-run.gif")).getImage();
    dinoJumpImg = new ImageIcon(getClass().getResource("./img/dino-jump.png")).getImage();
    dinoDeadImg = new ImageIcon(getClass().getResource("./img/dino-dead.png")).getImage();
    cactus1Img = new ImageIcon(getClass().getResource("./img/cactus1.png")).getImage();
    cactus2Img = new ImageIcon(getClass().getResource("./img//cactus2.png")).getImage();
    cactus3Img = new ImageIcon(getClass().getResource("./img//cactus3.png")).getImage();
    trackImg = new ImageIcon(getClass().getResource("./img//track.png")).getImage();
    gameOverImg = new ImageIcon(getClass().getResource("./img/game-over.png")).getImage();
    restartImg = new ImageIcon(getClass().getResource("./img/reset.png")).getImage();
    cloudImg = new ImageIcon(getClass().getResource("./img/cloud.png")).getImage();

    //Dino
    Dino = new Block(DinoX, DinoY,DinoWidth, DinoHeight, dinoImg);

    //Cactus
    cactusArray = new ArrayList<Block>();
    //cloud
     cloudArray = new ArrayList<>();

    // gameloop = new Timer(1000/60,this);//60 frames per second(1000ms),update
    gameloop = new Timer(16,this);
    gameloop.start();

    //track
    track = new Block(trackX, trackY, trackWidth, trackHeight, trackImg);
    // //place cactus timer
    // placeCactusTimer = new Timer(1500 , new ActionListener() {
    //     @Override
    //     public void actionPerformed(ActionEvent e){
    //         placeCactus();
    //     }
    // });
    // placeCactusTimer.start();


}   
void placeCloud() {

    if (gameOver) return;

    int y = (int)(Math.random() * (boardheight / 2)); // upper half

    Block cloud = new Block(boardwidth, y, cloudWidth, cloudHeight, cloudImg);

    cloudArray.add(cloud);
}

void placeCactus(){
    if(gameOver){return ;}
        int MAX_CACTUS = 5;
    if (cactusArray.size() >= MAX_CACTUS) return;

    double placeCactusChance = Math.random();// 0 - 0.99999
    if(placeCactusChance > .90){ // 10% chances 
            Block cactus = new Block(cactusX, cactusY, cactus3Width, cactusHeight, cactus3Img);
            cactusArray.add(cactus);    
    }else if(placeCactusChance > .70){ 
            Block cactus = new Block(cactusX, cactusY, cactus2Width, cactusHeight, cactus2Img);  
            cactusArray.add(cactus);    
    }else{
            Block cactus = new Block(cactusX, cactusY, cactus1Width, cactusHeight, cactus1Img);
            cactusArray.add(cactus);    
        }
}
public void paintComponent(Graphics g){
    super.paintComponent(g);
    draw(g);
}
public void draw(Graphics g){
    // draw clouds (background layer)
for (int i = 0; i < cloudArray.size(); i++) {
    Block cloud = cloudArray.get(i);
    g.drawImage(cloud.img, cloud.x, cloud.y, cloud.width, cloud.height, null);
}
//Dino
    g.drawImage(Dino.img, Dino.x, Dino.y, DinoWidth,DinoHeight,null);
    //cactus
    for(int i =0 ;i<cactusArray.size();i++){
        Block cactus = cactusArray.get(i);
        g.drawImage(cactus.img ,cactus.x ,cactus.y ,cactus.width ,cactus.height ,null);
    }
    //score
    g.setColor(Color.black);
    g.setFont(new Font("Courier",Font.PLAIN,32));
    if(gameOver){
        g.drawString("GAME OVER: "+ String.valueOf(score),10,35);
    }else{
        g.drawString(String.valueOf(score),10,35);
    }

    //track
    
    g.drawImage(track.img, trackX1, trackY, trackWidth, trackHeight, null);
    g.drawImage(track.img, trackX2, trackY, trackWidth, trackHeight, null);

    //Icon
    if (gameOver) {
    int centerX = boardwidth / 2;
    int centerY = boardheight / 2;

    // Game Over image
    int goWidth = 386;
    int goHeight = 40;

    g.drawImage(gameOverImg,
        centerX - goWidth / 2,
        centerY - 80,
        goWidth,
        goHeight,
        null
    );

    // Restart button
    int reWidth = 70;
    int reHeight = 60;

    g.drawImage(restartImg,
        centerX - reWidth / 2,
        centerY,
        reWidth,
        reHeight,
        null
    );
}
//Highest Score
if(highScore>0){
    g.drawString("HI: "+highScore,boardwidth-200,35);
}

}
public void move(){
if (VelocityY < 0) {
    VelocityY += gravity * 0.8;  // going up
} else {
    VelocityY += gravity * 1.5;  // falling
}

Dino.y += VelocityY;
// ground collision
if (Dino.y >= DinoY) {
    Dino.y = DinoY;
    VelocityY = 0;
    Dino.img = dinoImg;
}
    // track movement
trackX1 += VelocityX;
trackX2 += VelocityX;

if (trackX1 <= -trackWidth) trackX1 = trackX2 + trackWidth;
if (trackX2 <= -trackWidth) trackX2 = trackX1 + trackWidth;

//cactus
for(int i = 0;i<cactusArray.size();i++){
    Block cactus = cactusArray.get(i);
    cactus.x += VelocityX;

    if(Collision(Dino,cactus)){
        gameOver = true;
        Dino.img = dinoDeadImg;
    }
    //Remove cactus array
        if (cactus.x + cactus.width < 0) {
        cactusArray.remove(i);
        i--; // IMPORTANT
    }
}
// cloud movement
for (int i = 0; i < cloudArray.size(); i++) {
    Block cloud = cloudArray.get(i);

    cloud.x += VelocityX / 4; // slower than cactus

    // remove off-screen
    if (cloud.x + cloud.width < 0) {
        cloudArray.remove(i);
        i--;
    }
}
score++;

spawnTimer++;
if (spawnTimer >= spawnInterval) {
placeCactus();
spawnTimer = 0;

// randomize next spawn
spawnInterval = 70 + (int)(Math.random() * 60);
}

cloudSpawnTimer++;

if (cloudSpawnTimer >= cloudSpawnInterval) {
    placeCloud();
    cloudSpawnTimer = 0;

    cloudSpawnInterval = 100 + (int)(Math.random() * 100);
}

if(gameOver){
    if(highScore<   score){
    highScore = score;
}
}
}

boolean Collision(Block a,Block b){
    return a.x<b.x + b.width &&  //Collision //a's top left corner doesn't reach b's top right corner
    a.x + a.width > b.x && //a's top right corner passes b's top left corner
    a.y <b.y + b.height && // a's top left corner doesn't reach b's bottom left corner
    a.y + a.height >b.y; // a's bottom left corner passes b's top left corner 
}
//reset function
void resetGame() {
    Dino.y = DinoY;
    Dino.img = dinoImg;
    VelocityY = 0;

    cactusArray.clear();
    score = 0;

    spawnTimer = 0;
    spawnInterval = 90;

    gameOver = false;

    gameloop.start();
}
@Override
public void actionPerformed(ActionEvent e) {
move();
repaint();
if(gameOver){
    // placeCactusTimer.stop();
    gameloop.stop();
}
}
@Override
public void keyPressed(KeyEvent e) {
if(e.getKeyCode() == KeyEvent.VK_SPACE){
    if(Dino.y == DinoY){
        VelocityY = jumpPower;
        Dino.img = dinoJumpImg;
    }
    if(gameOver){
       resetGame();
    }
}
}
@Override
public void keyReleased(KeyEvent e) {

}
@Override
public void keyTyped(KeyEvent e) {

}
}
