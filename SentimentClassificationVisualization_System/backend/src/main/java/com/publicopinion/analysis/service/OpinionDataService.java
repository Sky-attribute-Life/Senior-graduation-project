package com.publicopinion.analysis.service;

import com.publicopinion.analysis.entity.OpinionData;
import com.publicopinion.analysis.repository.OpinionDataRepository;
import org.springframework.stereotype.Service;

@Service
public class OpinionDataService extends CrudService<OpinionData> {
    public OpinionDataService(OpinionDataRepository repository) { super(repository); }
}
