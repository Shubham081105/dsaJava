//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Box n=new Box();
    List<Integer> l1=List.of(1,2,3,4);
    System.out.println(n.max(l1));
    n.printElement(l1);
    List<Employee> employeeList=new ArrayList<>();
    employeeList.add(new Employee(24,"Shubham",55000));
    employeeList.add(new Employee(24,"Sahil",12000));
    employeeList.add(new Employee(25,"Sidhant",50000));
//    System.out.println("Before Sort"+employeeList);
//    Collections.sort(employeeList);
//    System.out.println("After Sort"+employeeList);
    System.out.println("Before Sort"+employeeList);
    employeeList.sort(Comparator.comparingInt((Employee e)->e.getAge())
            .thenComparing(Comparator.comparingInt((Employee::getSalary)).reversed())
    );
    System.out.println("After Sort"+employeeList);
    List<Employee> empList=employeeList.stream()
            .filter(e->e.getSalary()>50000)
            .toList();
    int totalSalary=employeeList.stream()
            .reduce(0,(a,b)-> a+b.getSalary(),Integer::sum);
    Employee secondHighestSalary=employeeList.stream()
            .sorted(Comparator.comparingInt(Employee::getSalary).reversed())
            .distinct()
            .skip(1)
            .findFirst().orElse(null);
    Map<Integer,Long> countPerAge=employeeList.stream()
            .collect(Collectors.groupingBy(Employee::getAge,Collectors.counting()));
    System.out.println(countPerAge);
    Map<Integer,List<String>> empMap=employeeList.stream()
            .collect(Collectors.groupingBy(Employee::getAge,Collectors.mapping(Employee::getName,Collectors.toList())));
    Map<Integer,Optional<Employee>> highestEmpByAge=employeeList.stream()
            .collect(Collectors.groupingBy(Employee::getAge,Collectors.maxBy(Comparator.comparingInt(Employee::getSalary))));
    Map<String, Integer> nameToSalary = employeeList.stream()
            .collect(Collectors.toMap(
                    Employee::getName,
                    Employee::getSalary,
                    (oldVal, newVal) -> newVal
            ));
    System.out.println(nameToSalary);
    System.out.println(highestEmpByAge);
}
