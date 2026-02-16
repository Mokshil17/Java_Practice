import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Important{

}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)//specifies to what the annotation applies 
@interface InvokeImmeadiately{
    int times() ;// can only be primitive type,class type,string or an array.  you can also add default values with the keyword default
}
class Cat{
    @Important
    String name="Stella";

    public void sound(){
        System.out.println("Meow");
    }
    @InvokeImmeadiately(times = 3)
    public void eat(){
        System.out.println("Crunch");
    }
}


public class Annotations {
    public static void main(String[] args) throws IllegalAccessException, InvocationTargetException {
        Cat pet=new Cat();
        if(pet.getClass().isAnnotationPresent(InvokeImmeadiately.class))//checks if annotation is there
            System.out.println("This class is very important");
        else
        System.out.println("This class is not very important");

        for(Method method : pet.getClass().getDeclaredMethods()){
            if(method.isAnnotationPresent(InvokeImmeadiately.class)){
                InvokeImmeadiately obj=method.getAnnotation(InvokeImmeadiately.class);
                for(int i=0;i<obj.times();i++)
                    method.invoke(pet);
            }
        }

        for(Field field :pet.getClass().getDeclaredFields() ){
            if(field.isAnnotationPresent(Important.class)){
                Object objectvalue=field.get(pet);
                if(objectvalue instanceof String stringvalue){
                    System.out.println(stringvalue.toUpperCase());
                }
            }
        }
    }
}
