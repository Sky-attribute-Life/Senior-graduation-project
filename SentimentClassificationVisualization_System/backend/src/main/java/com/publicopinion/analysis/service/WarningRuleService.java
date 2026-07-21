package com.publicopinion.analysis.service;

import com.publicopinion.analysis.entity.WarningRule;
import com.publicopinion.analysis.repository.WarningRuleRepository;
import org.springframework.stereotype.Service;

@Service
public class WarningRuleService extends CrudService<WarningRule> {
    public WarningRuleService(WarningRuleRepository repository) { super(repository); }
}
