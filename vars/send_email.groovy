// Emails the build result to the default recipients set in Jenkins.
def call(String result) {
  emailext(
    to: '$DEFAULT_RECIPIENTS',
    subject: "${env.JOB_NAME} #${env.BUILD_NUMBER}: ${result}",
    body: "Result: ${result}\nImage tag: ${env.IMAGE_TAG}\nDetails: ${env.BUILD_URL}"
  )
}
