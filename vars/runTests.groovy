def call(Map config = [:]) {

    echo "Running tests for ${config.appName}"

    sh """
        ${config.testCommand}
    """
}
