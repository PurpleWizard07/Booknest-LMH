package com.booknest.repository;

import com.booknest.Member;
import com.booknest.RegularMember;  // You'll create this soon
import com.booknest.config.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MySQLMemberRepository implements MemberRepository {

    public MySQLMemberRepository() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC Driver not found.", e);
        }
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            DatabaseConfig.getUrl(), 
            DatabaseConfig.getUsername(), 
            DatabaseConfig.getPassword()
        );
    }

    @Override
    public void addMember(Member member) {
        String sql = "INSERT INTO members (id, name, email) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, member.getId());
            ps.setString(2, member.getName());
            ps.setString(3, member.getEmail());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error inserting member", e);
        }
    }

    @Override
    public Optional<Member> findById(String id) {
        String sql = "SELECT id, name, email FROM members WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                // Create a concrete Member subclass instance
                Member member = new RegularMember(
                    rs.getString("id"),
                    rs.getString("name"),
                    rs.getString("email")
                );
                return Optional.of(member);
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException("Error finding member by ID", e);
        }
    }

    @Override
    public List<Member> findAll() {
        String sql = "SELECT id, name, email FROM members";
        List<Member> members = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                members.add(new RegularMember(
                    rs.getString("id"),
                    rs.getString("name"),
                    rs.getString("email")
                ));
            }
            return members;
        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving members", e);
        }
    }
}
