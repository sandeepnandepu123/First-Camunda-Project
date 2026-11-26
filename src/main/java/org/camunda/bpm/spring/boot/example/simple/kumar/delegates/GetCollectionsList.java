package org.camunda.bpm.spring.boot.example.simple.kumar.delegates;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class GetCollectionsList implements JavaDelegate {
    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {
        System.out.println("Executing collections list from delegate...");
        List<String> collectionsList = Arrays.asList("Grapes","Mango","Banana");
        delegateExecution.setVariable("collectionVariableList",collectionsList);
        System.out.println(collectionsList.size());

        List<String> cookiesList = Arrays.asList("oreo","Good day","Hide & Seek");
        delegateExecution.setVariable("cookiesVariableList",cookiesList);
        System.out.println(cookiesList.size());


    }
}
