package org.camunda.bpm.spring.boot.example.simple.kumar.delegates;

import org.camunda.bpm.engine.delegate.BpmnError;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component
public class creditScoreCheck implements JavaDelegate {
    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {
        System.out.println("Executing from credit score check delegate...");
        Integer creditScore = (Integer) delegateExecution.getVariable("creditScore");
        if (creditScore > 750){
            delegateExecution.setVariable("isApproved",true);
        }
        else if(creditScore>300 && creditScore<=700) {
            delegateExecution.setVariable("isApproved",false);
        }
        else {
            throw new BpmnError("checkCreditScoreError","credit score below the threshold limit is not acceptable");

        }

        System.out.println("The acceptable credit score is  " + creditScore);



    }
}
