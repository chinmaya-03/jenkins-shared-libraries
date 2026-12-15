// Waits for SonarQube's answer and stops the build if the quality gate fails.
def call() {
  timeout(time: 5, unit: 'MINUTES') {
    waitForQualityGate abortPipeline: true
  }
}
