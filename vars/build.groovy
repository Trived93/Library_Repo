
def call(String mavenGoal = "clean install") {
    echo "Running Maven build with goal: ${mavenGoal}"
    sh "mvn ${mavenGoal}"
    echo "Maven build completed successfully."
}
