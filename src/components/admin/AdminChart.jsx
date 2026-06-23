import { useEffect, useState } from "react";
import { Chart } from "primereact/chart";
import axios from "axios";

const AdminChart = () => {

    const chartApi ="http://localhost:8080/api/officer/admin-stat";
    const [chartData, setChartData] =useState({});
    const [chartOptions, setChartOptions] =useState({});

    useEffect(() => {
        const config_details = {
            headers: {
                Authorization:"Bearer " + localStorage.getItem("token")
            }
        };
        const getAdminStat = async () => {
            try {
                const resp = await axios.get(chartApi,config_details);
                const data = {
                    labels: resp.data.label,
                    datasets: [
                        {
                            label: resp.data.title,
                            data: resp.data.count,
                            backgroundColor: [
                                "#8B5CF6",
                                "#06B6D4",
                                "#F59E0B",
                                "#10B981"
                            ],
                            borderRadius: 8,
                            borderWidth: 0
                        }
                    ]
                };
                const options = {
                    responsive: true,
                    maintainAspectRatio: false,
                    plugins: {
                        legend: {
                            display: false
                        }
                    },
                    scales: {
                        y: {

                            beginAtZero: true,

                            grid: {
                                color: "#E5E7EB"
                            },

                            ticks: {
                                color: "#6B7280"
                            }
                        },

                        x: {
                            grid: {
                                display: false
                            },

                            ticks: {
                                color: "#374151"
                            }
                        }
                    }
                };
                setChartData(data);
                setChartOptions(options);
            }
            catch (err) {
                console.log(err);
            }
        };
        getAdminStat();
    }, []);
    return (
        <div className="admin-chart-card">
            <div className="admin-chart-header">
                <div>
                    <h4>
                        Dashboard Analytics
                    </h4>
                    <p>
                        Overview of system statistics
                    </p>
                </div>
            </div>
            <div className="admin-chart-wrapper">
                <Chart type="bar" data={chartData} options={chartOptions}/>
            </div>
        </div>

    );
};

export default AdminChart;