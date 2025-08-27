pipelineJob('service-B') {
    description('Pipeline job for service-B running on linux maven agent')
    definition {
        cpsScm {
            scm {
                git {
                    remote {
                        url('https://github.com/Maede-alv/jenkins-pr-1.git')
                        credentials('github-token')
                    }
                    branch('*/master')
                }
            }
            scriptPath('Jenkinsfile')
        }
    }
    triggers {
        scm('H/2 * * * *')
    }
}