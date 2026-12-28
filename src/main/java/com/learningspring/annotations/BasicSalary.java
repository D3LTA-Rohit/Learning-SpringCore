package com.learningspring.annotations;

import org.springframework.stereotype.Component;

/*  @Component("id of the bean") if id not mentioned then a default bean id will 
    be made according to the name of the class like, BasicSalary --> basicSalary.

    But if class name is like "HDStream" with first two letters capital then,
    default bean-id will be same as class name, i.e, HDStream --> HDStream. 
*/
@Component 
public class BasicSalary implements Salary {

    @Override
    public String showSalary() {
        return "300000 per annum";
    }

}
