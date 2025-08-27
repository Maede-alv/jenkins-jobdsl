pipelineJob('service-C') {
    description('Pipeline job for service-C running on linux docker agent')
    definition {
        cpsScm {
            scm {
                git {
                    remote {
                        url('https://github.com/Maede-alv/react-demo-actions.git')
                        credentials('git-token1')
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