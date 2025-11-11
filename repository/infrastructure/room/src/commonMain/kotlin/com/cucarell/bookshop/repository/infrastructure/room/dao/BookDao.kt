package com.cucarell.bookshop.repository.infrastructure.room.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.cucarell.bookshop.repository.infrastructure.room.entities.BookEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookDao {
    @Upsert
    suspend fun upsert(book: BookEntity)

    @Query("SELECT * FROM books")
    fun getBooks(): Flow<List<BookEntity>>
}
/*
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBook(book: BookEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAuthor(author: AuthorEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookAuthorCrossRef(crossRef: BookAuthorCrossRef)

    @Query("SELECT id FROM authors WHERE name = :authorName")
    suspend fun getAuthorIdByName(authorName: String): Long?

    @Query("DELETE FROM book_author_cross_ref WHERE bookIsbn = :isbn")
    suspend fun deleteCrossRefsForBook(isbn: String)

    @Transaction
    @Query("SELECT * FROM books")
    fun getBooksWithAuthors(): Flow<List<BookWithAuthors>>
 */
