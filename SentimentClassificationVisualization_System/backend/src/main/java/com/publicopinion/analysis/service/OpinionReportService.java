package com.publicopinion.analysis.service;

import com.publicopinion.analysis.entity.OpinionReport;
import com.publicopinion.analysis.repository.OpinionReportRepository;
import org.springframework.stereotype.Service;

@Service
public class OpinionReportService extends CrudService<OpinionReport> {
    public OpinionReportService(OpinionReportRepository repository) { super(repository); }
}
