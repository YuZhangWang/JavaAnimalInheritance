package wang.yuzhang;

/***********************************
 * @author: YuZhangWang
 * @date: 2021/9/13 21:18
 * @link: https://www.yuzhang.wang/
 ***********************************/
public class Animal
{
    // 种类
    protected String Kind;
    // 名称
    protected String Name;
    // 身高
    protected double Height;

    // 吃
    public void Eat(String Food)
    {
        System.out.println("J");
        System.out.println("Animal eat " + Food);
    }

    public Animal()
    {
        System.out.println("H");
    }

    public Animal(String Kind, String Name, double Height)
    {
        System.out.println("G");
        this.Kind = Kind;
        this.Name = Name;
        this.Height = Height;
    }

    {
        System.out.println("E");
    }

    static
    {
        System.out.println("F");
    }
}
