package com.publicopinion.analysis.service;

import com.publicopinion.analysis.entity.WarningInfo;
import com.publicopinion.analysis.repository.WarningInfoRepository;
import org.springframework.stereotype.Service;

@Service
public class WarningInfoService extends CrudService<WarningInfo> {
    public WarningInfoService(WarningInfoRepository repository) { super(repository); }
}
