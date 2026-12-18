def call(Map config = [:]) {

    echo "Building Docker image: ${config.image}"

    sh """
        docker build \
          -t ${config.image}:${config.tag} \
          .
    """
}
