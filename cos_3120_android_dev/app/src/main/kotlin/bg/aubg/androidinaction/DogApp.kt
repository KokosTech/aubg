package bg.aubg.androidinaction

import android.app.Application
import bg.aubg.androidinaction.data.BreedRepository
import bg.aubg.androidinaction.data.Network
import bg.aubg.androidinaction.data.PetStore

/** Made once when the app starts. It holds what the whole app shares: the repository and the pet store. */
class DogApp : Application() {
    val repository by lazy { BreedRepository(Network.api, assets) }
    val petStore by lazy { PetStore(this) }
}
