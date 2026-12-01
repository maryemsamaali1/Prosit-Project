package esprit.canditature.entity;

import jakarta.persistence.*;

@Entity
public class Candidature {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false)
        private String street;

        @Column(name = "candidate_id", nullable = false)
        private Long candidateId;

        @Column(name = "job_id", nullable = false)
        private String jobId;

        @Column(name = "local_date", nullable = false)
        private String localDate; // Also fixed variable naming convention (lowercase 'l')

}