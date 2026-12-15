// Checks npm packages for known security holes, and the code for leaked secrets.
def call() {
  sh 'trivy fs --scanners vuln,secret --severity HIGH,CRITICAL --ignore-unfixed --skip-dirs "**/node_modules" --exit-code 1 --no-progress .'
}
