def call(Map config = [:]) {

    echo "Building application: ${config.appName}"

    sh """
        ${config.buildCommand}
    """
}
