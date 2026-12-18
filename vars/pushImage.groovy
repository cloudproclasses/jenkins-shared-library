def call(Map config = [:]) {

    withCredentials([
        usernamePassword(
            credentialsId: config.credentialsId,
            usernameVariable: 'DOCKER_USER',
            passwordVariable: 'DOCKER_PASS'
        )
    ]) {

        sh """
            echo "\$DOCKER_PASS" | docker login \
              ${config.registry} \
              -u "\$DOCKER_USER" \
              --password-stdin

            docker push ${config.image}:${config.tag}

            docker logout ${config.registry}
        """
    }
}
