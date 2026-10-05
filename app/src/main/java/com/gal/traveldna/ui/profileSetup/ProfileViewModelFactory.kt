package com.gal.traveldna.ui.profileSetup



import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.gal.traveldna.data.repository.ProfileRepository

/**
 * Factory responsible for creating [ProfileViewModel] instances.
 *
 * [ProfileViewModel] requires a [ProfileRepository] in its constructor,
 * so the default ViewModel creation mechanism cannot create it by itself.
 *
 * This factory receives the repository and provides it when creating
 * the [ProfileViewModel].
 *
 * @param repository Repository used by [ProfileViewModel] for saving
 * and loading the user's travel profile.
 */
class ProfileViewModelFactory(
    private val repository: ProfileRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(ProfileViewModel::class.java)) {

            @Suppress("UNCHECKED_CAST")
            return ProfileViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}