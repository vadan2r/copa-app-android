import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class MainViewModelFactory(
    private val getMatches: GetMatchesUseCase,
    private val enable: EnableNotificationUseCase,
    private val disable: DisableNotificationUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return MainViewModel(getMatches, enable, disable) as T
    }
}
