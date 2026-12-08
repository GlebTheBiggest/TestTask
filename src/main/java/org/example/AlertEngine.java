package org.example;

import java.util.ArrayList;
import java.util.List;

public class AlertEngine {
    private List<AlertRule> ruleList;

    public AlertEngine() {
        this.ruleList = new ArrayList<>();
    }

    public List<AlertRule> getRuleList() {
        return ruleList;
    }

    public void addToRuleList(AlertRule rule) {
        this.ruleList.add(rule);
    }

    public void check(int input) {
        StringBuilder message = new StringBuilder();
        for (int i = 1; i <= input; i++) {
            for (int j = 0; j < this.ruleList.size(); j++) {
                if (getRuleList().get(j).isDivide(i)) {
                    message.append(getRuleList().get(j).alert());
                }
            }
            if (message.isEmpty()) {
                System.out.println(i);
            } else {
                System.out.println(message);
                message.setLength(0);
            }
        }
    }
}