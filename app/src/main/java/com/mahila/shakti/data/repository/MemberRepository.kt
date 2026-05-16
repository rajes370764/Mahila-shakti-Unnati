package com.mahila.shakti.data.repository

import com.mahila.shakti.data.local.dao.MemberDao
import com.mahila.shakti.data.local.entity.MemberEntity
import com.mahila.shakti.domain.model.Member
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MemberRepository @Inject constructor(
    private val dao: MemberDao
) {
    fun getMembers(): Flow<List<MemberEntity>> = dao.getMembers()

    fun getAllActiveMembers(): Flow<List<Member>> = dao.getMembers().map { entities ->
        entities.filter { it.isActive }.map { it.toDomain() }
    }

    fun searchMembers(query: String): Flow<List<Member>> = dao.getMembers().map { entities ->
        entities.filter { it.isActive && it.name.contains(query, ignoreCase = true) }.map { it.toDomain() }
    }

    fun getActiveMemberCount(): Flow<Int> = dao.getMembers().map { members ->
        members.count { it.isActive }
    }

    suspend fun getMemberById(id: Int): Member? = dao.getMemberById(id)?.toDomain()

    suspend fun getMemberNameById(id: Int): String? = dao.getMemberNameById(id)

    suspend fun addMember(member: MemberEntity) {
        dao.insert(member)
    }

    suspend fun saveMember(member: Member) {
        dao.insert(member.toEntity())
    }

    suspend fun updateMember(member: Member) {
        dao.insert(member.toEntity())
    }

    suspend fun deactivateMember(id: Int) {
        dao.getMemberById(id)?.let {
            dao.insert(it.copy(isActive = false))
        }
    }

    suspend fun deleteMember(member: MemberEntity) {
        dao.delete(member)
    }

    private fun MemberEntity.toDomain() = Member(
        memberId = id,
        name = name,
        phone = phone,
        address = address,
        joiningDate = joiningDate,
        isActive = isActive
    )

    private fun Member.toEntity() = MemberEntity(
        id = memberId,
        name = name,
        phone = phone,
        address = address,
        joiningDate = joiningDate,
        isActive = isActive
    )
}
