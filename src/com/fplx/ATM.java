package com.fplx;

import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class ATM
{
    private ArrayList<Account> accounts = new ArrayList<Account>();
    //在ATM中创建一个Account类型的一个集合，集合之中存放的是各个用户对象
    private Scanner sc = new Scanner(System.in);
    public void start(){
        while(true)
        {
            System.out.println("----------欢迎来到ATM系统----------");
            System.out.println("请选择您要进行的行为");
            System.out.println("1.用户登录");
            System.out.println("2.用户开户");
            int index;
            index = sc.nextInt();
            switch (index){
                case 1:
                   if(accounts.size()==0) System.out.println("系统中没有用户，请先创建用户");
                   else go();//进入登录前置系统
                   break;
                case 2:
                    createAccount();//创建一个用户对象
                    break;
                default :
                    System.out.println("您的输入有误,没有该操作，请重新输入");
            }
        }
    }
    private void go()
    {
        System.out.println("----------请输入用户卡号----------");
        int n=0;
        while (true) {
            String card=sc.next();
            Account acc=idcardfind(card);//查询用户对象存不存在，存在返回该用户，不存在返回null
            if(acc==null) {//用户不存在
                System.out.println("用户不存在，请重新输入");
                if(++n==5) {
                    System.out.println("----------多次输入有误，请重新选择----------");
                    break;
                }
            }
            else {//用户存在
                while (true) {
                    System.out.println("请输入密码");
                    String word=sc.next();
                    if(word.equals(acc.getPassWord())) {//密码正确
                        login(acc);//进入登录系统
                        break;//退出死循环
                    }
                    else System.out.println("密码错误，请重新输入");//密码不正确
                }
                break;
            }
        }
    }
    private void createAccount(){
        System.out.println("----------系统开户操作----------");
        Account acc=new Account();//新建一个account的对象
        System.out.println("请输入用户名称");
        String name = sc.next();
        acc.setUserName(name);
        while (true) {//性别
            System.out.println("请输入用户性别");
            char sex=sc.next().charAt(0);
            if(sex!='男'&&sex!='女') {
                System.out.println("您输入的性别有误，请重新输入");
            }
            else {
                acc.setSex(sex);
                break;
            }
        }
        while (true) {//密码
            System.out.println("----------请您输入密码----------");
            String password = sc.next();
            System.out.println("----------请您输入确认密码----------");
            String OKpassword = sc.next();
            if(OKpassword.equals(password))//判断两次输入的密码是否一致
            {
                acc.setPassWord(OKpassword);
                break;
            }
            else
            {
                System.out.println("两次密码不一致,请重新输入");
            }
        }
        while (true) {//金额限制
            System.out.println("----------请输入每次取钱金额限制----------");
            double limit=sc.nextDouble();
            if(limit<0) System.out.println("请输入大于等于0的数");
            else {
                acc.setLimit(limit);
                break;
            }
        }
        String idcard=createidcard();
        acc.setIdCard(idcard);
        accounts.add(acc);
        System.out.println("恭喜你创建用户成功，欢迎您：" + acc.getUserName() + "您的卡号是："+acc.getIdCard());
        //往集合里面添加成员
    }
    private String createidcard(){//创建一个全新的卡号
        String card=new String();
        Random r=new Random();
        while (true) {
            for(int i=0;i<9;i++)
            {
                int x=r.nextInt(10);
                card+=x;
            }
            if(idcardfind(card)==null)return card;//这一步是为了保障卡号没有重复
            card="";//卡号有重复，就把卡号清空重新来一次
        }
    }

    private Account idcardfind(String card){//利用卡号来寻找集合对象存不存在，存在就返回集合对象，不存在就返回null
        for(int i=0;i<accounts.size();i++)
        {
            Account acc=accounts.get(i);
            if(acc.getIdCard().equals(card)) {
                return acc;
            }
        }
        return null;
    }

    private void login(Account acc){
        int index= 0;
        while (true) {
            System.out.println("----------欢迎来到用户登录界面----------");
            System.out.println("1.展示用户信息");
            System.out.println("2.存钱");
            System.out.println("3.取钱");
            System.out.println("4.转账");
            System.out.println("5.修改密码");
            System.out.println("6.退出登录");
            System.out.println("7.注销账号");
            System.out.println("请输入您需要进行的操作");
            index = sc.nextInt();
            switch (index) {
                case 1:
                    showAccount(acc);//展示用户个人信息
                    break;
                case 2:
                    savemoney(acc);//存钱
                    break;
                case 3:
                    draw(acc);//取钱
                    break;
                case 4:
                    transfer(acc);//转账
                    break;
                case 5:
                    changepassword(acc);//更改密码
                    break;
                case 6:
                    return;//直接退出函数
                case 7:
                    if(delete(acc))return;
                    break;
                default:
                    System.out.println("您的输入有误，请重新输入");
            }
        }
    }
    private void showAccount(Account acc){
        System.out.println("卡号:"+acc.getIdCard());
        System.out.println("欢迎您"+acc.getUserName());
        System.out.println("性别:"+acc.getSex());
        System.out.println("您账户的余额为："+acc.getMoney());
        System.out.println("您账户的限额为："+acc.getLimit());
    }
    private void savemoney(Account acc){//存钱
        while (true) {
            System.out.println("请输入您要存钱的金额");
            double money = sc.nextDouble();
            if (money < 0) System.out.println("您的输入有误，亲重新输入");
            else {
                double save=acc.getMoney();
                acc.setMoney(save+money);
                System.out.println("您的余额为："+acc.getMoney());
                break;
            }
        }
    }
    private void draw(Account acc){//取钱
        while (true) {
            System.out.println("请输入您需要取出的金额");
            double money=sc.nextDouble();
            if (money < 0) System.out.println("您的输入有误，请重新输入");
            else
            {
                double save=acc.getMoney();
                if (save-money<0)System.out.println("余额不足，请重新输入");
                else if(money>acc.getLimit())System.out.println("超出金额限制"+"金额限制为："+acc.getLimit());
                else
                {
                    {
                        int n=0;
                        while (true)
                        {
                            System.out.println("请输入密码");
                            String password = sc.next();
                            if (password.equals(acc.getPassWord())) {
                                acc.setMoney(save - money);
                                System.out.println("余额为："+acc.getMoney());
                                break;
                            }
                            else
                            {
                                if (++n == 5) {
                                    System.out.println("多次输入错误，放弃取钱");
                                    break;
                                }
                                System.out.println("密码错误，请重新输入");
                            }
                        }
                    }
                    break;
                }
            }
        }
    }
    private void transfer(Account acc)//转账
    {
        while (true) {
            System.out.println("请输入您需要转账对象的卡号");
            String idcrad=sc.next();
            Account acc1=idcardfind(idcrad);//查询该卡号下的号主，就是找到转账对象
            if(acc1==null) System.out.println("未找到该卡号，请重新输入");
            else//找到了该卡号下的号主
            {
                while (true) {
                    System.out.println("请输入需要转帐的金额");
                    double amount=sc.nextDouble();//输入转账金额，放到amount里面保存
                    double save=acc.getMoney();//取出自身的余额
                    if (save-amount<0)System.out.println("余额不足，请重新输入");//判断是否可以进行转账
                    else if(amount>acc.getLimit())System.out.println("超过取钱金额，请重新输入");
                    else//条件全部成立，进行转账
                    {
                        int n=0;
                        while (true) {//这层循环的作用是判断密码是否正确
                            System.out.println("请输入密码");
                            String password=sc.next();
                            if(password.equals(acc.getPassWord())) {//成立时进行转账
                                acc1.setMoney(acc1.getMoney()+amount);//先让转账对象收到转账
                                acc.setMoney(save-amount);//自身余额减去转账金额
                                System.out.println("您的余额为："+acc.getMoney());//输出自身余额
                                break;
                            }
                            else {
                                if(++n==5) {
                                    System.out.println("多次输入错误，放弃转账");
                                    break;
                                }
                                System.out.println("密码错误，请重新输入");
                            }
                        }
                        break;
                    }
                }
                break;
            }
        }
    }
    private void changepassword(Account acc)//更改密码
    {
        int n=0;
        while (true) {
            System.out.println("请输入旧密码");
            String oldpassword=sc.next();
            if(oldpassword.equals(acc.getPassWord())) {
                System.out.println("请输入新密码");
                acc.setPassWord(sc.next());
                break;
            }
            else{
                if(++n==5) {
                    System.out.println("密码输入错误次数过多，请稍后再试");
                    break;
                }
                System.out.println("旧密码输入错误，请重新输入");
            }
        }
    }
    private boolean delete(Account acc){
        int i;
        for(i=0;i<accounts.size();i++)
            if(accounts.get(i)==acc)break;
        while (true) {
            System.out.println("您是否确认注销");
            System.out.println("1.是的");
            System.out.println("2.不是");
            int x=sc.nextInt();
            if(acc.getMoney()!=0) {
                System.out.println("账户中还有剩余资金，请取出后再注销");
                return false;
            }
            if(x==1)
            {
                accounts.remove(i);
                System.out.println("感谢您的使用，下次再见");
                return true;
            }
            else if(x==2)
            return false;
            else System.out.println("输入错误，请重新输入");
        }
    }
}
