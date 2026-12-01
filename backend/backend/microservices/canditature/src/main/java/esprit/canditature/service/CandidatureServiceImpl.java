package esprit.canditature.service;

import esprit.canditature.FeignClient.CandidatClient;
import esprit.canditature.FeignClient.JobClient;
import esprit.canditature.dto.Candidate;
import esprit.canditature.dto.CandidatureRequest;
import esprit.canditature.dto.CandidatureResponse;
import esprit.canditature.dto.JobResponse;
import esprit.canditature.repository.CandidatureRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CandidatureServiceImpl implements ICandidatureService {

    private final CandidatClient candidatClient;
    private final JobClient jobClient;
    private final CandidatureRepository candidatureRepository;

    @Override
    public CandidatureResponse add(CandidatureRequest request) {
        Candidate candidate = candidatClient.findById(request.candidateId());
        JobResponse job = jobClient.findById(request.jobId());

        return null;
    }
}