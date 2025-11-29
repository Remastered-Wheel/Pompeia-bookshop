package com.cucarell.bookshop.repository.infrastructure.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert
import com.cucarell.bookshop.repository.infrastructure.room.entities.AuthorEntity
import com.cucarell.bookshop.repository.infrastructure.room.entities.BookAuthorCrossRef
import com.cucarell.bookshop.repository.infrastructure.room.entities.BookEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertBook(book: BookEntity)

    // If the author exists, ignore it and continue with the same ID
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAuthors(author: List<AuthorEntity>): List<Long>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertBookAuthorCrossRefs(crossRefs: List<BookAuthorCrossRef>)

    @Query("DELETE FROM book_author_cross_ref WHERE bookIsbn = :isbn")
    suspend fun deleteCrossRefsForBook(isbn: String)

    @Query("SELECT id FROM authors WHERE name IN (:names)")
    suspend fun getAllAuthorsId(names: List<String>): List<Long>

    @Query("""
        SELECT books.*, a.* FROM books
        LEFT JOIN book_author_cross_ref ref ON books.isbn = ref.bookIsbn
        LEFT JOIN authors a ON ref.authorId = a.id
    """)
    // TODO PagingSource
    fun getBookWithAuthors(): Flow<Map<BookEntity, List<AuthorEntity>>>

    @Query("SELECT DISTINCT name FROM authors WHERE searchableName LIKE '%' || :query || '%'")
    suspend fun getAuthorsName(query: String): List<String> // TODO PagingSource<Int, String>
}
