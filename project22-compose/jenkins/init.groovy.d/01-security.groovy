import jenkins.model.*
import hudson.security.*

def j = Jenkins.get()

def realm = new HudsonPrivateSecurityRealm(false)
def pw = System.getenv('PIPELINE_USER_PASSWORD') ?: 'ChangeMe123!'
if (realm.getUser('pipeline') == null) {
    realm.createAccount('pipeline', pw)
}
j.setSecurityRealm(realm)

def strategy = new GlobalMatrixAuthorizationStrategy()
strategy.add(Jenkins.READ, "pipeline")
strategy.add(Item.READ, "pipeline")
strategy.add(Item.BUILD, "pipeline")
strategy.add(Item.DISCOVER, "pipeline")

j.setAuthorizationStrategy(strategy)
j.save()
println "Security applied: anonymous disabled; 'pipeline' is non-admin."
