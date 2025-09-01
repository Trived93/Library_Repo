// checkout.groovy
// A reusable step to checkout a GitHub repository on the given branch.
// By default, it checks out the "SRC" branch.

def call(String repoUrl, String branch = "SRC") {
    echo "Checking out source code from ${repoUrl} on branch ${branch}"
    checkout([
        $class: 'GitSCM',
        branches: [[name: "*/${branch}"]],
        doGenerateSubmoduleConfigurations: false,
        extensions: [],
        submoduleCfg: [],
        userRemoteConfigs: [[url: repoUrl]]
    ])
    echo "Checkout completed successfully."
}
