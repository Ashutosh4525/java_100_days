package seven;

import java.util.Optional;

public class FunctionalOperations {
    static void main(String[] args) {
        Optional<String>name=Optional.of("Java");
        Optional<String> empty=Optional.ofNullable(null);

        //ifPresent() only execute if value is present
        name.ifPresent(v->{
            System.out.println(v);
            System.out.println("no v");
        });
        empty.ifPresent(v->{
            System.out.println(v);
            System.out.println("no v");
        });
        //map()
        Optional<String>nameup=name.map((v)->v.toUpperCase());
        System.out.println(nameup.orElse("def"));
        //filter()
        name.filter(f->f.startsWith("J")).ifPresent(System.out::println);

        //combined or chained
        name.filter(n->n.startsWith("J"))
                .map(String::toUpperCase)
                .ifPresent(System.out::println);
    }
}
