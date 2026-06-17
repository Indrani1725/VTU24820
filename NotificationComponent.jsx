/**
 * NotificationComponent.jsx
 * React component to display top 10 unread notifications
 * 
 * Features:
 * - Display notifications in a table format
 * - Filter by notification type
 * - Mark notifications as read
 * - Sort by priority and timestamp
 * - Responsive design
 * - Real-time updates (can be extended)
 * 
 * Usage:
 * import NotificationComponent from './NotificationComponent';
 * <NotificationComponent />
 */

import React, { useState, useEffect } from 'react';
import './NotificationComponent.css'; // Import CSS file

// Notification component
const NotificationComponent = () => {
    // State for notifications
    const [notifications, setNotifications] = useState([]);
    const [filteredNotifications, setFilteredNotifications] = useState([]);
    const [selectedType, setSelectedType] = useState('All');
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);

    // Sample notification data
    const sampleNotifications = [
        { 
            id: "a1b2c3d4", 
            type: "Placement", 
            message: "New internship opening", 
            timestamp: "2026-04-22 17:52:10", 
            viewed: false 
        },
        { 
            id: "b283218f", 
            type: "Placement", 
            message: "CSX Corporation hiring", 
            timestamp: "2026-04-22 17:51:18", 
            viewed: false 
        },
        { 
            id: "d146095a", 
            type: "Result", 
            message: "mid-sem", 
            timestamp: "2026-04-22 17:51:30", 
            viewed: false 
        },
        { 
            id: "ea836726", 
            type: "Result", 
            message: "project-review", 
            timestamp: "2026-04-22 17:50:42", 
            viewed: false 
        },
        { 
            id: "e5c4ff20", 
            type: "Result", 
            message: "project-review", 
            timestamp: "2026-04-22 17:50:18", 
            viewed: false 
        },
        { 
            id: "cf2885a6", 
            type: "Result", 
            message: "project-review", 
            timestamp: "2026-04-22 17:49:54", 
            viewed: false 
        },
        { 
            id: "f1e2d3c4", 
            type: "Event", 
            message: "career fair tomorrow", 
            timestamp: "2026-04-22 17:52:20", 
            viewed: false 
        },
        { 
            id: "81589ada", 
            type: "Event", 
            message: "farewell", 
            timestamp: "2026-04-22 17:51:06", 
            viewed: false 
        },
        { 
            id: "1cfce5ee", 
            type: "Event", 
            message: "tech-fest", 
            timestamp: "2026-04-22 17:50:06", 
            viewed: false 
        }
    ];

    // Function to get priority weight for sorting
    const getPriorityWeight = (type) => {
        switch (type) {
            case 'Placement':
                return 3;
            case 'Result':
                return 2;
            case 'Event':
                return 1;
            default:
                return 0;
        }
    };

    // Function to sort notifications by priority and timestamp
    const sortNotifications = (notifs) => {
        return [...notifs].sort((a, b) => {
            const weightA = getPriorityWeight(a.type);
            const weightB = getPriorityWeight(b.type);

            // Sort by weight first (descending)
            if (weightA !== weightB) {
                return weightB - weightA;
            }

            // Sort by timestamp (newer first)
            return new Date(b.timestamp) - new Date(a.timestamp);
        });
    };

    // Load notifications on component mount
    useEffect(() => {
        try {
            // Simulate API call delay
            setTimeout(() => {
                // Sort notifications by priority
                const sorted = sortNotifications(sampleNotifications);
                setNotifications(sorted);
                setFilteredNotifications(sorted);
                setLoading(false);
            }, 500);
        } catch (err) {
            setError('Failed to load notifications');
            setLoading(false);
        }
    }, []);

    // Handle type filter change
    const handleFilterChange = (type) => {
        setSelectedType(type);
        if (type === 'All') {
            setFilteredNotifications(notifications);
        } else {
            setFilteredNotifications(
                notifications.filter(notif => notif.type === type)
            );
        }
    };

    // Handle mark as read
    const handleMarkAsRead = (id) => {
        const updated = notifications.map(notif =>
            notif.id === id ? { ...notif, viewed: true } : notif
        );
        setNotifications(updated);

        if (selectedType === 'All') {
            setFilteredNotifications(updated);
        } else {
            setFilteredNotifications(
                updated.filter(notif => notif.type === selectedType)
            );
        }
    };

    // Get type badge class
    const getTypeBadgeClass = (type) => {
        switch (type) {
            case 'Placement':
                return 'badge-placement';
            case 'Result':
                return 'badge-result';
            case 'Event':
                return 'badge-event';
            default:
                return '';
        }
    };

    // Calculate statistics
    const stats = {
        total: notifications.filter(n => !n.viewed).length,
        placement: notifications.filter(n => n.type === 'Placement' && !n.viewed).length,
        result: notifications.filter(n => n.type === 'Result' && !n.viewed).length,
        event: notifications.filter(n => n.type === 'Event' && !n.viewed).length
    };

    if (loading) {
        return (
            <div className="notification-container">
                <div className="loading">
                    <p>Loading notifications...</p>
                    <div className="spinner"></div>
                </div>
            </div>
        );
    }

    if (error) {
        return (
            <div className="notification-container">
                <div className="error">
                    <p>⚠️ {error}</p>
                </div>
            </div>
        );
    }

    return (
        <div className="notification-container">
            {/* Header */}
            <div className="notification-header">
                <h1>📬 Notification Priority System</h1>
                <p>Top 10 Unread Notifications - Afford Medical Stage 1</p>
            </div>

            {/* Statistics Cards */}
            <div className="statistics">
                <div className="stat-card">
                    <div className="stat-number">{stats.total}</div>
                    <div className="stat-label">Total Unread</div>
                </div>
                <div className="stat-card">
                    <div className="stat-number">{stats.placement}</div>
                    <div className="stat-label">Placement</div>
                </div>
                <div className="stat-card">
                    <div className="stat-number">{stats.result}</div>
                    <div className="stat-label">Results</div>
                </div>
                <div className="stat-card">
                    <div className="stat-number">{stats.event}</div>
                    <div className="stat-label">Events</div>
                </div>
            </div>

            {/* Filter Buttons */}
            <div className="filter-section">
                <button
                    className={`filter-btn ${selectedType === 'All' ? 'active' : ''}`}
                    onClick={() => handleFilterChange('All')}
                >
                    All
                </button>
                <button
                    className={`filter-btn ${selectedType === 'Placement' ? 'active' : ''}`}
                    onClick={() => handleFilterChange('Placement')}
                >
                    Placement
                </button>
                <button
                    className={`filter-btn ${selectedType === 'Result' ? 'active' : ''}`}
                    onClick={() => handleFilterChange('Result')}
                >
                    Result
                </button>
                <button
                    className={`filter-btn ${selectedType === 'Event' ? 'active' : ''}`}
                    onClick={() => handleFilterChange('Event')}
                >
                    Event
                </button>
            </div>

            {/* Notifications List */}
            <div className="notifications-list">
                {filteredNotifications.length === 0 ? (
                    <div className="no-notifications">
                        <p>No {selectedType !== 'All' ? selectedType.toLowerCase() : ''} notifications</p>
                    </div>
                ) : (
                    filteredNotifications.map((notif, index) => (
                        <div key={notif.id} className="notification-card">
                            <div className="notification-rank">#{index + 1}</div>
                            <div className="notification-type">
                                <span className={`badge ${getTypeBadgeClass(notif.type)}`}>
                                    {notif.type}
                                </span>
                            </div>
                            <div className="notification-content">
                                <p className="notification-message">{notif.message}</p>
                                <p className="notification-timestamp">{notif.timestamp}</p>
                            </div>
                            <div className="notification-actions">
                                {!notif.viewed && (
                                    <button
                                        className="mark-read-btn"
                                        onClick={() => handleMarkAsRead(notif.id)}
                                        title="Mark as read"
                                    >
                                        ✓
                                    </button>
                                )}
                                {notif.viewed && (
                                    <span className="read-indicator">Read</span>
                                )}
                            </div>
                        </div>
                    ))
                )}
            </div>

            {/* Priority Legend */}
            <div className="priority-legend">
                <div className="legend-title">Priority Levels:</div>
                <div className="legend-items">
                    <div className="legend-item">
                        <span className="legend-color placement"></span>
                        <span className="legend-text"><strong>Placement</strong> - Weight: 3 (Highest)</span>
                    </div>
                    <div className="legend-item">
                        <span className="legend-color result"></span>
                        <span className="legend-text"><strong>Result</strong> - Weight: 2 (Medium)</span>
                    </div>
                    <div className="legend-item">
                        <span className="legend-color event"></span>
                        <span className="legend-text"><strong>Event</strong> - Weight: 1 (Lowest)</span>
                    </div>
                </div>
            </div>

            {/* Footer */}
            <div className="notification-footer">
                <p>💡 Newer notifications appear first within the same priority level.</p>
                <p>🔄 Last updated: {new Date().toLocaleString()}</p>
            </div>
        </div>
    );
};

export default NotificationComponent;
