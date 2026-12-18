def call(Map config = [:]) {

    echo "Deploying application: ${config.appName}"

    sh """
        docker rm -f ${config.appName} || true

        docker run -d \
          --name ${config.appName} \
          -p ${config.hostPort}:${config.containerPort} \
          ${config.image}:${config.tag}
    """
}
