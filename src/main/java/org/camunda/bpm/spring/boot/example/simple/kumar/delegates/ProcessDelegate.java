package org.camunda.bpm.spring.boot.example.simple.kumar.delegates;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("ProcessDelegate")
public class ProcessDelegate implements JavaDelegate {
    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {
        Number gpa = (Number)delegateExecution.getVariable("gpa");
        Number discount = (Number) delegateExecution.getVariable("discountRate");

        System.out.println("student gpa");
        System.out.println("approved discount :" + discount + "%");
        System.out.println("Process completed");
    }
}
