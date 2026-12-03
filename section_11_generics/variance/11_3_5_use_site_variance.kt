package kotlin_in_action.section_11_generics.variance

// 11.3.5 - Specifying variance for type occurrence via use-site variance

/*
    Use-site variance дозволяє задавати коваріантність або контрваріантність типу безпосередньо в місці його
    використання, не змінюючи оголошення узагальненого класу.
    - out T — коваріантна проєкція. Дозволяє читати значення як T, але забороняє передавати значення T для запису.
    - in T — контрваріантна проєкція. Дозволяє передавати значення T для запису, але обмежує читання типом Any?.

    Це особливо корисно для інваріантних типів, наприклад MutableList<T> або власних generic-класів.
*/

// Завдання 1: Реалізувати узагальнений клас MediaStorage<T>, який зберігає та дозволяє додавати медіафайли.
// Реалізувати функцію printFiles() з коваріантною проєкцією та addPhotos() з контрваріантною.
open class MediaFile(val name: String)
class Photo(name: String, val resolution: String) : MediaFile(name)
class Video(name: String, val duration: Int) : MediaFile(name)

class MediaStorage<T>(private val files: MutableList<T>) {
    fun getFiles(): List<T> = files
    fun addFile(file: T) {
        files.add(file)
    }
}

fun printFiles(storage: MediaStorage<out MediaFile>) {
    print(storage.getFiles().joinToString(", ") { it.name })
}

fun addPhotos(storage: MediaStorage<in Photo>, photos: List<Photo>) {
    photos.forEach {
        storage.addFile(it)
    }
}

fun main() {
    println("Task 1")
    val mediaStorage = MediaStorage(
        files = mutableListOf(
            MediaFile("file1.wav"),
            Photo("photo1.jpg", "300 x 300"),
            Video("video1.mp4", 20)
        )
    )
    val photoStorage = MediaStorage(
        files = mutableListOf(
            Photo("photo1.jpg", "300 x 300"),
            Photo("photo2.jpg", "300 x 300"),
        )
    )

    val videoStorage = MediaStorage(
        files = mutableListOf(
            Video("video1.mp4", 30),
            Video("video2.mp4", 20),
        )
    )

    // Параметр storage використовує коваріантну проєкцію. Тому функція приймає MediaStorage<MediaFile>
    // та сховища будь-яких його підтипів: MediaStorage<Photo> і MediaStorage<Video>.
    print("Media Files: ")
    printFiles(mediaStorage)
    print("\nVideo Files: ")
    printFiles(videoStorage)
    print("\nPhoto Files: ")
    printFiles(photoStorage)

    val photoList = mutableListOf(
        Photo("photo1.jpg", "300 x 300"),
        Photo("photo2.jpg", "300 x 300"),
    )
    // Параметр storage використовує контрваріантну проєкцію. Тому функція приймає MediaStorage<Photo>
    // та сховища його батьківських типів, наприклад MediaStorage<MediaFile>.
    addPhotos(mediaStorage, photos = photoList)
    addPhotos(photoStorage, photoList)
//    addPhotos(videoStorage, photoList)
}