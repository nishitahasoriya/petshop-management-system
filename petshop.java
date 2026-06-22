import java.io.*;
import java.util.*;
class petshop
{
int x,tags;
Scanner in;
public static void main(String args[])
{
int c;
String un1,un2,ps1,ps2;
petshop p=new petshop();
try{
Scanner in=new Scanner(System.in);
FileInputStream wel=new FileInputStream("welcome.txt");
FileReader va=new FileReader("valid.txt");
BufferedReader valid =new BufferedReader(va);
while(true)
{
c=wel.read();
if(c==-1)
break;
System.out.print((char)c);
}
int tags=0;
un1=valid.readLine();
ps1=valid.readLine();
for(int i=0;i<3;i++)
{
System.out.println("enter username");
un2=in.nextLine();
System.out.println("enter password");
ps2=in.nextLine();
if(un1.equals (un2)&&ps1.equals (ps2))
{
System.out.println("WELCOME"+un1);
p.menu();
tags=1;
break;
}
else
{
System.out.println("try again");
if(i==2)
{
System.out.print("sorry,max attempt GOOD BYE");
System.exit(0);
}
}
}
if(tags==0)
{
System.out.print("wrong user and password");
}
}
catch(Exception ob)
{
System.out.print("error"+ob);
}
}
void menu()
{
int ch;
in=new Scanner(System.in);
while(true)
{
System.out.println("1.ADD PET");
System.out.println("2.VIEW PET");
System.out.println("3.DELETE PET");
System.out.println("4.SELL PET");
System.out.println("5.PET REPORT");
System.out.println("ENETER YOUR CHOICE!");
ch=in.nextInt();
switch(ch){
case 1:
add();
break;
 
case 2:
view();
break;

case 3:
del();
break;

case 4:
sell();
break;

case 5:
report();
break;

default:
System.out.print("wrong choice");
}
System.out.println("\n continue ? y-yes n-no");
char c1=in.next().charAt(0);
System.exit(0);
}
}
void view()
{
String da,pt,pq,pp,pg,pc,al;
int t,p,q,g;
try
{
FileReader rd=new FileReader("petinfo.txt");
BufferedReader re=new BufferedReader(rd);
System.out.println("****************pet info****************");
System.out.println("TYPE----- QTY------COST-------M/F-------COLOR");
while(true)
{ 
da=re.readLine();
if(da==null)
break;
//pt_pq@pp#pg&pc
t=da.indexOf('_');
q=da.indexOf('@');
p=da.indexOf('#');
g=da.indexOf('&');
pt=da.substring(0,t);
pq=da.substring(t+1,q);
pp=da.substring(q+1,p);
pg=da.substring(p+1,g);
pc=da.substring(g+1);
System.out.printf("\n%-12s %-5s %-10s %-10s %-10s",pt,pq,pp,pg,pc);
}
System.out.println();
re.close();
rd.close();
}
catch(Exception ob)
{

System.out.println("Error"+ob);
}
}
void report()
{
String da,pt,pq,pp,pg,pc,al;
int t,p,q,g;
try
{
FileReader rd=new FileReader("petsell.txt");
BufferedReader re=new BufferedReader(rd);
System.out.println("***************PET REPORT***************");

System.out.println("TYPE----- QTY------COST-------M/F-------COLOR");

while(true)
{ 
da=re.readLine();
if(da==null)
break;
//pt_pq@pp#pg&pc
t=da.indexOf('_');
q=da.indexOf('@');
p=da.indexOf('#');
g=da.indexOf('&');


pt=da.substring(0,t);
pq=da.substring(t+1,q);
pp=da.substring(q+1,p);
pg=da.substring(p+1,g);
pc=da.substring(g+1);
System.out.printf("\n%-12s %-5s %-10s %-10s %-10s",pt,pq,pp,pg,pc);
System.out.println();
}
re.close();
rd.close();
}
catch(Exception ob)
{

System.out.println("Error"+ob);
}
}
void add()
{
String da,pt,pq,pp,pg,pc,al="";
char c1;
in=new Scanner(System.in);
try{
RandomAccessFile file=new RandomAccessFile ("petinfo.txt","rw");
file.seek(file.length());
do{
System.out.println("eneter  pet type");
pt=in.next();
System.out.println("eneter pet quantity");
pq=in.next();
System.out.println("eneter pet price");
pp=in.next();
System.out.println("eneter pet gender");
pg=in.next();
System.out.println("eneter pet color");
pc=in.next();
al=pt+"_"+pq+"@"+pp+"#"+pg+"&"+pc+"\r\n";
file.write(al.getBytes());
System.out.println("continue? y-yes n-no");
c1=in.next().charAt(0);
}
while(c1=='y');
file.close();

System.out.println("NEW RECORD ADDED SUCSESFULLLY...");
}

catch(Exception o)
{
System.out.println("error"+o);
}
}
void del()
{
String petname,pt,pp,pg,pc,pq,al,da;
int tag=0,t,p,q,g,c;
System.out.println("enter pet type");
in=new Scanner(System.in);
petname=in.next();
try{
FileReader rd= new FileReader("petinfo.txt");
BufferedReader re =new BufferedReader(rd);
FileWriter wr=new FileWriter("temp.txt");
BufferedWriter br=new BufferedWriter(wr);
while(true)
{ 
da=re.readLine();
if(da==null)
break;
//pt_pq@pp#pg&pc
t=da.indexOf('_');
q=da.indexOf('@');
p=da.indexOf('#');
g=da.indexOf('&');


pt=da.substring(0,t);
pq=da.substring(t+1,q);
pp=da.substring(q+1,p);
pg=da.substring(p+1,g);
pc=da.substring(g+1);
al=pt+"_"+pq+"@"+pp+"#"+pg+"&"+pc+"\r\n";
if(pt.equals(petname))
{
   tag=1;
}
else
{
br.write(al);
}
}
re.close();
rd.close();
br.close();
wr.close();
if(tag==1)
{
FileReader rd1=new FileReader("temp.txt");
BufferedReader re1=new BufferedReader(rd1);
FileWriter wr1=new FileWriter("petinfo.txt");
BufferedWriter ww1=new BufferedWriter(wr1);
while (true)
{
da=re1.readLine();
if(da==null)
break;
ww1.write(da+"\n");
}
re1.close();
rd.close();
ww1.close();
wr1.close();
System.out.println(petname+"FOUND AND DELETED");
}
else
{
System.out.println("NOT FOOUND");
}
}
catch(Exception o)
{
System.out.println("error");
}
}
void sell()
{
String petname,pt,pp,pg,pc,pr,pq,al,da;
int tag=0,t,p,q,g,c,num,n;
System.out.println("enter pet type to sell");
in=new Scanner(System.in);
petname=in.next();
System.out.println("enter pet quantity to sell");
in=new Scanner(System.in);
num=in.nextInt();
try{
FileReader rd= new FileReader("petinfo.txt");
BufferedReader re =new BufferedReader(rd);
FileWriter wr=new FileWriter("temp.txt");
BufferedWriter br=new BufferedWriter(wr);
RandomAccessFile file=new RandomAccessFile("petsell.txt","rw");
file.seek(file.length());
while(true)
{ 
da=re.readLine();
if(da==null)
break;
//pt_pq@pp#pg&pc
t=da.indexOf('_');
q=da.indexOf('@');
p=da.indexOf('#');
g=da.indexOf('&');


pt=da.substring(0,t);
pq=da.substring(t+1,q);
pp=da.substring(q+1,p);
pg=da.substring(p+1,g);
pc=da.substring(g+1);
n=Integer.parseInt(pq);
if(pt. equals(petname)&& num<=n)
{
n=n-num;
pq=Integer.toString(num);
pr=pt+"_"+pq+"@"+pp+"#"+pg+"&"+pc+"\r\n";
file.write(pr.getBytes());
pq=Integer.toString(n);
if(n!=0)
{
al=pt+"_"+pq+"@"+pp+"#"+pg+"&"+pc+"\r\n";
br.write(al);
}
tag=1;
}
else
{
al=pt+"_"+pq+"@"+pp+"#"+pg+"&"+pc+"\r\n";
br.write(al);
}
}
re.close();
rd.close();
br.close();
wr.close();
file.close();
if(tag==1)
{
FileReader rd1=new FileReader("temp.txt");
BufferedReader re1=new BufferedReader(rd1);
FileWriter wr1=new FileWriter("petinfo.txt");
BufferedWriter ww1=new BufferedWriter(wr1);
while (true)
{
da=re1.readLine();
if(da==null)
break;
ww1.write(da+"\n");
}
re1.close();
rd.close();
ww1.close();
wr1.close();
System.out.println(petname+"FOUND AND UPDATED");
}
else
{
System.out.println("NOT FOOUND");
}
}
catch(Exception o)
{
System.out.println("error");
}
}
}

