import java.util.*;
import java.util.stream.*;
class Oop{
	public static void main(String[] args){
		List<String>  names=List.of("Ashik","Thiru","Sujan","Yaseer");
		List<String> result=names.stream().filter(n->n.startsWith("A")).collect(Collectors.toList());
		System.out.println(result);
	}
}