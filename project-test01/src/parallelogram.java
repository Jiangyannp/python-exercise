public class parallelogram {
	private int width;
	private int height;

	public  void setWidth(int width) {
		this.width = width;
	}
	public  int getWidth() {
		return width;
	}
	
	public  void setHeight(int height) {
		this.height = height;
	}
	public  int getHeight() {
		return height;
	}
	
	public void showGram() {
		System.out.println("now drawing a parallelgram which width is "+width+"and height is "+height);
			}
	
	public void draw() {
		for (int i = 1; i <= height; i++) {
			//打印空格
			for (int j = 1; j <= height-i; j++) {
				System.out.print(" ");}//注意不要用prinln自动换行了
			//打印符号	
			for (int j = 0; j < width; j++) {
					System.out.print("$");}
			//换行
			System.out.println();
		}
	}
}
